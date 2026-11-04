"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0,
                 end_when_no_pipes: bool = True):
        """
        Initialize the game with world dimensions and physics parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        self.bird: Bird = Bird(
            x=100, 
            y=300, 
            width=30, 
            height=20
        )
        self.pipes: List[Pipe] = []
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = end_when_no_pipes
    
    def flap(self) -> None:
        """
        Make the bird flap if the game is running.
        """
        if self.state == 'running':
            self.bird.flap()
    
    def step(self) -> None:
        """
        Advance the game by one time step.
        Applies physics, movement, collision detection, and scoring.
        """
        # Early exit if game is over
        if self.state != 'running':
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
        
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Check scoring and pipe removal
        for pipe in self.pipes:
            if pipe.active:
                # Check if bird passed the pipe
                if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                    pipe.scored = True
                    self.score += 1
                
                # Mark pipe as inactive if it's off-screen
                if pipe.x + pipe.width < 0:
                    pipe.active = False
        
        # Check if all pipes are inactive and end condition is met
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe instance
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
        
        # Reset score and state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing bird, pipes, score, and state information
        """
        return {
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
                'width': self.bird.width,
                'height': self.bird.height,
                'alive': self.bird.alive,
                'collided': self.bird.collided
            },
            'pipes': [
                {
                    'x': pipe.x,
                    'width': pipe.width,
                    'gap_y': pipe.gap_y,
                    'gap_size': pipe.gap_size,
                    'active': pipe.active,
                    'scored': pipe.scored
                }
                for pipe in self.pipes
            ],
            'score': self.score,
            'state': self.state
        }