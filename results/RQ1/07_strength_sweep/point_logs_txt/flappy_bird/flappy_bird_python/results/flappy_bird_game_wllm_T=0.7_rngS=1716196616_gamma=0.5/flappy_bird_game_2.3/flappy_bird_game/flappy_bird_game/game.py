"""
Game orchestration module for the Flappy Bird implementation.
Handles step sequencing, physics, collisions, scoring, and game state management.
"""

from typing import List, Dict, Tuple
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float, end_when_no_pipes: bool = True):
        """
        Initialize the game with world dimensions, physics parameters, and game settings.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether to end game when no active pipes remain
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        self.end_when_no_pipes: bool = end_when_no_pipes
        
        # Initialize bird at center of world
        self.bird: Bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its velocity.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game at the specified position and properties.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipe segments
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def step(self) -> None:
        """
        Execute one game step, updating bird position, pipe positions,
        checking collisions, scoring, and game state transitions.
        """
        # Skip step if game is not running
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
            
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Check collisions with pipes
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
        # Check scoring for passed pipes
        for pipe in self.pipes:
            if (pipe.active and 
                not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                pipe.scored = True
                self.score += 1
                
        # Remove off-screen pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird to initial position
        self.bird.reset(
            x=self.world_width // 3,
            y=self.world_height // 2
        )
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """
        Get current game state as a dictionary for inspection.
        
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
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed'
        }