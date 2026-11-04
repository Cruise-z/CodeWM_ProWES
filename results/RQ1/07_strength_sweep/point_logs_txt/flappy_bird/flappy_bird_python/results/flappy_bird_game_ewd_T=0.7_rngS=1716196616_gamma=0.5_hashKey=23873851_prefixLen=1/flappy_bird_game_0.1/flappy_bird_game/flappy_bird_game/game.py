"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game state and mechanics."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with given parameters.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """
        Advance the game by one time step.
        
        Applies gravity to the bird, moves pipes, checks collisions,
        updates scores, and handles game state transitions.
        """
        if self.state != "running":
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check if bird collides with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
            # Check scoring - bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
        # Check if all pipes are off-screen and game should end
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = "completed"

    def flap(self) -> None:
        """
        Make the bird flap.
        
        Applies a flap impulse to the bird's vertical velocity.
        """
        if self.state != "running":
            return
        self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Pipe's x position (left edge)
            width: Pipe width
            gap_y: Y position of the gap center
            gap_size: Height of the gap

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Resets the bird's position, clears pipes, resets score and state.
        """
        self.bird.reset(x=100, y=300)
        self.pipes.clear()
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information including:
            - score: Current score
            - game_over: Boolean indicating if game is over
            - completed: Boolean indicating if game is completed
            - bird: Dictionary with bird's position and velocity
            - pipes: List of dictionaries with pipe information
        """
        return {
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed",
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy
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