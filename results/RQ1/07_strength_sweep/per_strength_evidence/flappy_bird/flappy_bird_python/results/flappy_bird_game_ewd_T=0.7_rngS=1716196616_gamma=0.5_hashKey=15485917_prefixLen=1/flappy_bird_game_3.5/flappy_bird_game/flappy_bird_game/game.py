"""Game orchestration for the Flappy Bird game."""

from typing import List, Dict, Any
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
    Handles step sequencing, gravity, movement, collisions, scoring, 
    reset, and completion states.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        
        # Initialize bird at starting position
        self.bird: Bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20,
            flap_impulse=-8.0
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state management
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = True

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies physics, movement, collision detection, and scoring.
        """
        # Skip step if game is over
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self._game_over()
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self._game_over()
                return
                
        # Check scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird passed the pipe
                if self.bird.x > pipe.x + pipe.width:
                    pipe.scored = True
                    self.score += 1
                    
        # Check if all pipes are off-screen and end condition is met
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if len(active_pipes) == 0:
                self.state = 'completed'

    def flap(self) -> None:
        """Make the bird flap, changing its vertical velocity."""
        self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy
        }

    def _game_over(self) -> None:
        """Internal method to handle game over state."""
        self.state = 'game_over'
        self.bird.collided = True