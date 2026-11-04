"""
Game orchestration module for the Flappy Bird implementation.
Handles step sequencing, gravity, movement, collisions, scoring, and reset.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with world dimensions and physics parameters.
        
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
        self.bird = Bird(x=world_width // 3, y=world_height // 2, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = True
    
    def step(self) -> None:
        """
        Advance the game state by one step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        if self.state != "running":
            return
        
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check if bird hits boundaries
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
        
        # Check collisions with pipes
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
        
        # Handle scoring when bird passes pipes
        for pipe in self.pipes:
            if pipe.active and not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
        
        # Remove off-screen pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = "completed"
    
    def flap(self) -> None:
        """
        Make the bird flap, applying upward impulse to its vertical velocity.
        """
        if self.state == "running":
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Pipe's x position (left edge)
            width: Pipe width
            gap_y: Center y position of the gap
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
        Clears pipes, resets bird position, and resets score and state.
        """
        self.bird.reset(x=self.world_width // 3, y=self.world_height // 2)
        self.pipes.clear()
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            "bird_x": self.bird.x,
            "bird_y": self.bird.y,
            "bird_velocity": self.bird.vy,
            "pipes": [
                {
                    "x": pipe.x,
                    "width": pipe.width,
                    "gap_y": pipe.gap_y,
                    "gap_size": pipe.gap_size,
                    "scored": pipe.scored
                } for pipe in self.pipes
            ],
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed"
        }