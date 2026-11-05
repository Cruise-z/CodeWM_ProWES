"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game's state, bird, pipes, scoring, and
    collision detection. It provides a deterministic step-based API
    for game progression.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = False):
        """Initialize the game with world dimensions and physics parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize the bird at the center of the world
        self.bird = Bird(
            x=world_width // 4,
            y=world_height // 2,
            width=30,
            height=20,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize empty pipes list
        self.pipes: List[Pipe] = []
        
        # Game state and score
        self.score = 0
        self.state = 'running'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def step(self) -> None:
        """Advance the game state by one step.
        
        This method applies gravity, updates positions, checks collisions,
        handles scoring, and manages game state transitions.
        """
        # Reset collision flag at start of step
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Handle scoring for passed pipes
        for pipe in self.pipes:
            if pipe.active and not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
        
        # Check if all pipes are gone and game should end
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position and clears all pipes.
        """
        # Reset bird to initial state
        self.bird.reset(
            x=self.world_width // 4,
            y=self.world_height // 2
        )
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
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
            'state': self.state,
            'end_when_no_pipes': self.end_when_no_pipes
        }