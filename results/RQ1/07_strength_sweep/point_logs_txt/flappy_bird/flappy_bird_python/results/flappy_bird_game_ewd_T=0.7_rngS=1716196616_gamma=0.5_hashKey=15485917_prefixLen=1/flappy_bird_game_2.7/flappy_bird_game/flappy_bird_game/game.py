"""Game orchestration for the Flappy Bird game."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
    This class manages the game state, bird, pipes, scoring, and collision detection.
    It provides a deterministic step-based API for controlling the game.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = False) -> None:
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Game state
        self.bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        # Reset collision flag at start of step
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = 'game_over'
            return
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check pipe collision
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = 'game_over'
                return
            
            # Scoring when bird passes pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if len(active_pipes) == 0:
                self.state = 'completed'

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
        
        # Reset score and state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information including score, 
            bird position/velocity, and pipe information
        """
        return {
            'score': self.score,
            'state': self.state,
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
                }
                for pipe in self.pipes
            ]
        }