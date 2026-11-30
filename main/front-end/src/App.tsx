import React from 'react';
import './App.css'; // import the css file to enable your styles.
import { GameState, Cell } from './game';
import { dir } from 'console';

//will ask java backend for new game 
//will listen for key events and send each one to back end
//draws the game the server backend sends back

interface Props { }

//when this state changes the component will redraw itself
interface State {
  //this is the game given from back end, null if no value there
  game: GameState | null;
}

//the component
class App extends React.Component<Props, State> {

  //check to see if game already asked for
  private initialized: boolean = false;

  /**
   * @param props has type Props
   */
  constructor(props: Props) {
    super(props)
    /**
     * state has type GameState as specified in the class inheritance.
     */
    //start with null 
    this.state = { game: null };
  }

  /**
   * Use arrow function, i.e., () => {} to create an async function,
   * otherwise, 'this' would become undefined in runtime. This is
   * just an issue of Javascript.
   */

  //ask backend server for new game
  //takes a level as string now
  newGame = async (level: string) => {
    //get new game from back end
    const response = await fetch(`/newgame?level=${level}`);
    //redraw new game
    this.setState({ game: await response.json() });
  }

  //handle all key events
  handleKey = async (event: KeyboardEvent) => {
    //ignore if no game or game over
    if (!this.state.game || this.state.game.gameOver || this.state.game.won) 
    {
      return;
    }
    
    //make the string to send
    let address = '';

    //decide what to add to address based on key
    switch(event.key) {
      case 'ArrowUp':
        address = `/move?dir=UP`;
        break;
      case 'ArrowDown':
        address = `/move?dir=DOWN`;
        break;
      case 'ArrowLeft':
        address = `/move?dir=LEFT`;
        break;
      case 'ArrowRight':
        address = `/move?dir=RIGHT`;
        break;

      //handles the fire arrow for cannon wasd
      case 'w':
      case 'W':
        address = `/fire?dir=UP`;
        break;
      case 's':
      case 'S':
        address = `/fire?dir=DOWN`;
        break;
      case 'a':
      case 'A':
        address = `/fire?dir=LEFT`;
        break;
      case 'd':
      case 'D':
        address = `/fire?dir=RIGHT`;
        break;

      //ignore other keys
      default:
        return; 
    }

    //if shift is involved and its a move command, add boost to string
    if(event.shiftKey && address.startsWith('/move')) 
    {
      address = address + '&boost=true';
    }

    //stop arrow keys from scrolling the page
    event.preventDefault(); 
    //send to the server backend
    const response = await fetch(address);
    //turn json into gamestate object
    const game: GameState = await response.json();
    //redraw page again
    this.setState({ game});
  }


  /**
   * This function will call after the HTML is rendered.
   * We update the initial state by creating a new game.
   * @see https://reactjs.org/docs/react-component.html#componentdidmount
   */
  componentDidMount(): void {
    /**
     * setState in DidMount() will cause it to render twice which may cause
     * this function to be invoked twice. Use initialized to avoid that.
     */
    if (!this.initialized) {
      this.newGame('normal');
      this.initialized = true;
    }

    //listen for key presses 
    window.addEventListener('keydown', this.handleKey);
  }

  //will stop listening for keys here, when component is removed
  componentWillUnmount(): void {
    window.removeEventListener('keydown', this.handleKey);
  }

  //draw one cell of map at a time, called by render
  renderCell(cell: Cell): React.ReactNode {
    //check if not null
    const game = this.state.game!;

    //check if users ship cell
    const isShip = game.ship.x === cell.x && game.ship.y === cell.y;

    //check if cell for boss monster
    const isBoss = game.bossMonster !== null && game.bossMonster.x === cell.x && game.bossMonster.y === cell.y;

    //check if there is a pirate on this square
    let pirateStrategy = '';
    for (let i = 0; i < game.pirates.length; i++) {
      //check each pirate
      if (game.pirates[i].x === cell.x && game.pirates[i].y === cell.y) {
        //if so, get the strategy it uses for image
        pirateStrategy = game.pirates[i].movementStrategy;
      }
    }

    //check if there is a monster here
    let isMonster = false;
    for (let i = 0; i < game.monsters.length; i++) {
      //check each monster
      if (game.monsters[i].x === cell.x && game.monsters[i].y === cell.y) {

        isMonster = true;
      }
    }
    
    //check if cannonball hit here with last hit
    const isHit = game.lastHit !== null && game.lastHit.x === cell.x && game.lastHit.y === cell.y;

    //check if a treasure is on square
    let isTreasure = false;
    if (game.treasure !== null && game.treasure.x === cell.x && game.treasure.y === cell.y) {
      isTreasure = true;
    }

    // pick what to draw based on what has become true
    // pirate, boss, monster, ship, or treasure
    let picture: React.ReactNode = null;

    //if hit by cannon, show cannonball image first
    if(isHit) 
    {
      picture = <img src="/cannonball.png" alt="cannonball hit"/>;
    } 
    else if (pirateStrategy === 'straight') 
    {
      //if stategy is straight, show the blue ship
      picture = <img src="/pship1.png" alt="pirate ship" title="pirate (straight)" />;
    } 
    else if(pirateStrategy === 'diagonal') 
    {
      //if strategy is diagonal, show the colorful ship
      picture = <img src="/pship2.png" alt="pirate ship" title="pirate (diagonal)" />;
    } 
    else if(pirateStrategy === 'range') 
    {
      //if strategy is diagonal, show the colorful ship
      picture = <img src="/pship2.png" alt="pirate ship" title="pirate (range)" />;
    } 
    else if (isBoss) 
    {
      //if it's the boss monster, show the boss saturated octopus image
      picture = <img src="/OctopusBoss.png" className="boss" alt="boss sea monster" title="boss monster" />;

    } 
    else if (isMonster) 
    {
      //if its a regular monster, show the octopus image

      picture = <img src="/Octopus.png" alt="sea monster" />;
    } 
    else if (isShip) 
    {
      //if its user ship, show the ship image
      picture = <img src="/ship.png" alt="your ship" />;
    } 
    else if (isTreasure) 
    {
      //if its a treasure, show the treasure emoji
      picture = <img src="/treasure.png" alt="treasure" />;
    }

    //set type to ocean for blue and island for green
    let squareType = 'ocean';
    if(cell.island) {
      squareType = 'island';
    }

    if(isTreasure)
    {
      //treasure is an ocean but with gold 
      squareType = 'ocean treasure';
    }

    //return the actuall cell to render with classes
    return (
      <div key={cell.x + ',' + cell.y} className={'cell ' + squareType}>
        {picture}
      </div>
    );
  }
  /**
   * The only method you must define in a React.Component subclass.
   * @returns the React element via JSX.
   * @see https://reactjs.org/docs/react-component.html
   */
  render(): React.ReactNode {
    /**
     * We use JSX to define the template. An advantage of JSX is that you
     * can treat HTML elements as code.
     * @see https://reactjs.org/docs/introducing-jsx.html
     */
    const game = this.state.game;
    //loading while wating for game
    if (!game) return <div>Loading…</div>;

    return (
      <div>
      {/*the grid of cells*/}
      <div id="board" 
        style={{ 
          gridTemplateColumns: `repeat(${game.size}, minmax(0, 1fr))`,
          gridTemplateRows: `repeat(${game.size}, minmax(0, 1fr))`
        }}>
          {/*makes every cell rendered cell*/}
          {game.cells.map(cell => this.renderCell(cell))}

        </div>
        {/*status ui counts*/}
        <p id="status">Boosts: {game.boostsLeft} (SHIFT + ARROW) &nbsp; Cannonballs: {game.cannonsLeft} (W A S D)</p>
        {/*ui for displaying game over won or lost. conditional &&*/}
        {game.gameOver && (
          <div id="gameover">
            <p>GAME OVER!</p>
            <button onClick={() => this.newGame('normal')}>Play Normal</button>
            <button onClick={() => this.newGame('hard')}>Play Hard</button>
          </div>
        )}
         {/*ui box that shows when you find the treasure */}
        {game.won && (
          <div id="gameover" className="win">
            <p>YOU WIN!</p>
            <button onClick={() => this.newGame('normal')}>Play Normal</button>
            <button onClick={() => this.newGame('hard')}>Play Hard</button>
          </div>
        )}
      </div>
    );
  }
}

export default App;