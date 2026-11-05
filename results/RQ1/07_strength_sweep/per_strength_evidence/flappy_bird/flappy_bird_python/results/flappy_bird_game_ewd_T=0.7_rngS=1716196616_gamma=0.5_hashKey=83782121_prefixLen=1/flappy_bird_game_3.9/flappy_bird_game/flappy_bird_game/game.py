"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity application, movement, collisions,
scoring, reset, and game state management.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_x: float = 100, bird_y: float = 300, bird_width: int = 30, bird_height: int = 20,
                 end_when_no_pipes: bool = True):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            bird_width: Width of the bird
            bird_height: Height of the bird
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(bird_x, bird_y, bird_width, bird_height)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = end_when_no_pipes

    def step(self) -> None:
        """
        Execute one game step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check collisions with pipes
        for pipe in self.pipes:
            if not pipe.active:
                continue
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
        # Handle scoring
        for pipe in self.pipes:
            if not pipe.active:
                continue
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
                
        # Remove inactive pipes
        self.pipes = [p for p in self.pipes if p.active and p.x + p.width > 0]
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = "completed"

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
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe

        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(100, 300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.

        Returns:
            Dictionary containing bird, pipes, score, and game state information
        """
        # Prepare bird data
        bird_data = {
            "x": self.bird.x,
            "y": self.bird.y,
            "vy": self.bird.vy
        }
        
        # Prepare pipes data
        pipes_data = []
        for pipe in self.pipes:
            pipes_data.append({
                "x": pipe.x,
                "width": pipe.width,
                "gap_y": pipe.gap_y,
                "gap_size": pipe.gap_size,
                "active": pipe.active,
                "scored": pipe.scored
            })
            
        return {
            "bird": bird_data,
            "pipes": pipes_data,
            "score": self.score,
            "game_state": self.state
        }