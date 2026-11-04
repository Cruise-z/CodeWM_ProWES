"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 end_when_no_pipes: bool = True):
        """
        Initialize the game with world dimensions, physics parameters, and settings.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to bird
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether to end game when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = end_when_no_pipes

    def step(self) -> None:
        """
        Advance the game state by one step.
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
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
        # Handle scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
                
        # Check if all pipes are off-screen and no more pipes to process
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = "completed"

    def flap(self) -> None:
        """
        Make the bird flap, applying upward impulse.
        """
        if self.state == "running":
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: X position of the pipe
            width: Width of the pipe
            gap_y: Y coordinate of the center of the gap
            gap_size: Height of the gap between pipes
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.bird.reset(x=100, y=300)
        self.pipes.clear()
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare bird data
        bird_data = {
            "x": self.bird.x,
            "y": self.bird.y,
            "vy": self.bird.vy,
            "alive": self.bird.alive,
            "collided": self.bird.collided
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
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed",
            "bird": bird_data,
            "pipes": pipes_data
        }