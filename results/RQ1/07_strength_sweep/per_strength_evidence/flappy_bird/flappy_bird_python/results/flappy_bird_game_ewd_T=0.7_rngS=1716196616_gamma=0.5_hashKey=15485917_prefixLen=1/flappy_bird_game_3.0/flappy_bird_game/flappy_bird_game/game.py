"""Game orchestration for the Flappy Bird game.

This module implements the main Game class which orchestrates the game state,
manages the bird and pipes, handles physics, collision detection, scoring,
and game flow control.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Main game class that orchestrates the Flappy Bird gameplay.
    
    This class manages the game state, bird, pipes, and handles all game logic
    including physics, collisions, scoring, and state transitions.
    """

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0) -> None:
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravitational acceleration applied to the bird
            pipe_speed: Horizontal speed at which pipes move toward the bird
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
        
        # Initialize pipes list
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = False

    def step(self) -> None:
        """Advance the game by one time step.
        
        This method applies gravity to the bird, updates bird position,
        moves pipes, checks for collisions, and handles scoring.
        """
        # Reset collision flag at start of step
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check for collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check for scoring (bird passed pipe)
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Remove inactive pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.active and pipe.x + pipe.width > 0]
        
        # Check for game completion (when no pipes and configured to end)
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears pipes,
        resets score, and sets the game state back to 'running'.
        """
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
            Dictionary containing current game information including:
            - score: Current score
            - state: Current game state ('running', 'game_over', 'completed')
            - bird_x: Bird's horizontal position
            - bird_y: Bird's vertical position
            - bird_velocity: Bird's vertical velocity
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy
        }