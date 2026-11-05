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
    the step-by-step execution of the game loop with deterministic behavior.
    """

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0):
        """Initialize a new Game instance.
        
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
        self.bird = Bird(
            x=100.0,
            y=world_height // 2,
            width=30,
            height=30,
            gravity=gravity
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == "running":
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies physics, movement, collision detection, and scoring.
        Updates game state based on collisions or completion conditions.
        """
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
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
        # Check for scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Score when bird passes the pipe's trailing edge
                if self.bird.x > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
                    
        # Remove off-screen pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not self.pipes:
            self.state = "completed"

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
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
        """Reset the game to its initial state."""
        self.bird.reset(
            x=100.0,
            y=self.world_height // 2
        )
        self.pipes.clear()
        self.score = 0
        self.state = "running"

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