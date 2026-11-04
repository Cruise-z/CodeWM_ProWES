"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Any
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 3.0):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        
        # Initialize bird at default position
        self.bird: Bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize pipes list
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = False
    
    def flap(self) -> None:
        """
        Make the bird flap.
        This applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()
    
    def step(self) -> None:
        """
        Advance the game by one time step.
        This handles gravity, movement, collisions, and scoring.
        """
        # Skip if game is over
        if self.state != 'running':
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move pipes and check for collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(self.pipe_speed)
            
            # Check for collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check for scoring (bird passed pipe)
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes
        self.pipes = [p for p in self.pipes if p.active]
        
        # Check for game completion (no active pipes and configured to end)
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = False
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipes_state.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
        
        return {
            'score': self.score,
            'state': self.state,
            'bird': bird_state,
            'pipes': pipes_state
        }