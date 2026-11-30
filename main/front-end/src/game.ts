//Needed values for Jackson to use in JSON key value pairs, as the keys

//square on map
interface Position {
  x: number;
  y: number;
}

//cell is position with flag for island
interface Cell extends Position {
  island: boolean;
}

//pirate is position with string for movement
interface Pirate extends Position {
  movementStrategy: string;
}

//game state variables for all game elements
interface GameState {
  size: number;
  cells: Cell[];
  ship: Position;
  pirates: Pirate[];
  monsters: Position[];
  gameOver: boolean;
  won: boolean;
  bossMonster: Position | null;
  treasure: Position | null;
  boostsLeft: number;
  cannonsLeft: number;
  lastHit: Position | null;
  level: string;
}

//make usable in other files
export type { GameState, Cell, Position, Pirate }