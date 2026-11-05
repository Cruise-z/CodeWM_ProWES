"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
    This class manages the game state, bird, pipes, and handles
    the step-by-step execution of the game logic including gravity,
    movement, collisions, scoring, and game state transitions.
    """

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0):
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at starting position
        self.bird = Bird(
            x=100.0,
            y=300.0,
            width=30,
            height=30,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == "running":
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies gravity, updates positions, checks collisions,
        handles scoring, and manages game state transitions.
        """
        # Early exit if game is not running
        if self.state != "running":
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check for boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self._game_over()
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self._game_over()
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Remove off-screen pipes and check for completion
        self._cleanup_pipes()
        
        # Check for game completion condition
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"

    def _game_over(self) -> None:
        """Transition the game to game over state."""
        self.state = "game_over"
        self.bird.collided = True

    def _cleanup_pipes(self) -> None:
        """Remove pipes that have moved off-screen and mark others as inactive."""
        # Filter out pipes that are completely off-screen to the left
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Mark remaining pipes as inactive if they've moved off-screen
        for pipe in self.pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False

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
        # Reset bird to initial position and state
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state and score
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False

    def get_state(self) -> Dict:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game information
        """
        return {
            "score": self.score,
            "state": self.state,
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": [
                {
                    "x": pipe.x,
                    "width": pipe.width,
                    "gap_y": pipe.gap_y,
                    "gap_size": pipe.gap_size,
                    "active": pipe.active,
                    "scored": pipe.scored
                }
                for pipe in self.pipes
            ]
        }