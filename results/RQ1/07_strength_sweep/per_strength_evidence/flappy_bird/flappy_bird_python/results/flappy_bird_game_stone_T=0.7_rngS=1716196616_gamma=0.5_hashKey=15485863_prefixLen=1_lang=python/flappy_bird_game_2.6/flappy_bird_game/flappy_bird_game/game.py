"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game logic."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 3.0):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Create the bird at the starting position
        self.bird = Bird(
            x=100,
            y=300,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize pipes list
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False
        
    def step(self) -> None:
        """
        Advance the game by one time step.
        
        This method applies gravity to the bird, moves pipes,
        checks for collisions, updates scores, and handles game state changes.
        """
        # Early exit if game is over
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
            
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
                
        # Check for game completion (no active pipes and end condition met)
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
            
    def flap(self) -> None:
        """
        Make the bird flap, changing its vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipes
            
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
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
        
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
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
                } for pipe in self.pipes
            ],
            'score': self.score,
            'state': self.state
        }