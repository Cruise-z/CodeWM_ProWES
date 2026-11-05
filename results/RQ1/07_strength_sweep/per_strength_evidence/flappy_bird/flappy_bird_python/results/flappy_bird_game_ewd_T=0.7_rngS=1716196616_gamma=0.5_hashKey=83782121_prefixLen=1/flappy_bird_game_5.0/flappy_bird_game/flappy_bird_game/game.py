"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity application, movement, collision detection,
scoring, reset, and game state management.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """
    Main game class that orchestrates the Flappy Bird gameplay.
    
    This class manages the game state, bird, pipes, and all game mechanics
    including physics, collisions, scoring, and state transitions.
    """

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 3.0):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Horizontal speed at which pipes move
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at default position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def flap(self) -> None:
        """
        Make the bird flap its wings.
        
        This applies an upward impulse to the bird's vertical velocity
        if the bird is alive.
        """
        if self.bird.alive:
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Initial horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the pipe's gap
            gap_size: Height of the pipe's gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def step(self) -> None:
        """
        Execute one game step.
        
        This method handles:
        - Applying gravity to the bird
        - Updating bird position
        - Moving pipes
        - Checking for collisions
        - Handling scoring
        - Managing game state transitions
        """
        # Skip step if game is over or completed
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check if bird hits boundary
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(self.pipe_speed)
            
            # Check collision with pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
            # Handle scoring when bird passes pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
        # Remove inactive pipes (those that have moved off screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = "completed"

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This restores the bird to its default position and clears all pipes.
        """
        # Reset bird to initial state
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
            Dictionary containing current game state information
        """
        return {
            "score": self.score,
            "state": self.state
        }