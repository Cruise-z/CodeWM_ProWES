"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity application, movement, collisions,
scoring, reset, and completion logic.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at center of screen
        self.bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=30
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False
    
    def step(self) -> None:
        """
        Execute one game step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        # Skip step if game is over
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
                
            # Check if bird passed the pipe (trailing edge)
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Remove inactive pipes (those that have moved off-screen)
        self.pipes = [p for p in self.pipes if p.active or p.x + p.width > 0]
        
        # Check if game is completed (no active pipes and end_when_no_pipes is True)
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = "completed"
    
    def flap(self) -> None:
        """
        Make the bird flap, changing its vertical velocity.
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
        # Reset bird to initial position
        self.bird.reset(
            x=self.world_width // 3,
            y=self.world_height // 2
        )
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing score, state, bird position, and pipe info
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
            "score": self.score,
            "state": self.state,
            "bird": bird_data,
            "pipes": pipes_data
        }