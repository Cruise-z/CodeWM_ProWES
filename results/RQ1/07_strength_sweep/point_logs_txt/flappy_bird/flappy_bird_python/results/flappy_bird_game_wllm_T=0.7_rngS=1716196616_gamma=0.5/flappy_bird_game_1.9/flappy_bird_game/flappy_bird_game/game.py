"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, physics, collisions, scoring, and game state management.
"""

from typing import List, Dict, Optional
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_x: float = 100, bird_y: float = 300, end_when_no_pipes: bool = True):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            end_when_no_pipes: Whether game ends when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=bird_x, y=bird_y, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = end_when_no_pipes

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its velocity.
        """
        if self.state == "running":
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap between pipe sections

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def step(self) -> None:
        """
        Advance the game state by one time step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        if self.state != "running":
            return

        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()

        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)

        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return

        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
            
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
            
            # Check if bird passed the pipe and hasn't been scored yet
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True

        # Check if all pipes are off-screen and game should end
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if len(active_pipes) == 0:
                self.state = "completed"

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict[str, object]:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information
        """
        return {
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
                } for pipe in self.pipes
            ],
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed",
            "running": self.state == "running"
        }