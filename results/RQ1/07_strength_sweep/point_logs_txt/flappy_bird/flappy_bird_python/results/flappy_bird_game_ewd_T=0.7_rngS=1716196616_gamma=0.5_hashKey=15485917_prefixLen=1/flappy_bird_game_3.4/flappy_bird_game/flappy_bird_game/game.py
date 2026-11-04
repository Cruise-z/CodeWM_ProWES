"""Game orchestration for the Flappy Bird game.

This module implements the core game logic including step sequencing,
gravity application, movement, collision detection, scoring, and state management.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics.

    This class manages the game state, bird, pipes, and all game logic
    including physics, collisions, scoring, and state transitions.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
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
        
        # Game state and scoring
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = False

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.

        This method applies gravity, updates positions, checks collisions,
        handles scoring, and manages game state transitions.
        """
        # Skip step if game is over or completed
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check for boundary collisions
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
                
            # Check if bird passed this pipe (scoring)
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Remove off-screen pipes and check for completion
        self._cleanup_pipes()
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'

    def _cleanup_pipes(self) -> None:
        """Remove pipes that are off-screen and mark remaining pipes as inactive if needed."""
        # Filter out pipes that are completely off the left side of the screen
        active_pipes = []
        for pipe in self.pipes:
            if pipe.x + pipe.width > 0:
                # Pipe is still visible or about to become visible
                active_pipes.append(pipe)
            else:
                # Pipe is completely off screen, mark as inactive
                pipe.active = False
        self.pipes = active_pipes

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
        resets score, and sets the game state back to running.
        """
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = False

    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.

        Returns:
            Dictionary containing current game information including score, state,
            bird position, and pipe information.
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