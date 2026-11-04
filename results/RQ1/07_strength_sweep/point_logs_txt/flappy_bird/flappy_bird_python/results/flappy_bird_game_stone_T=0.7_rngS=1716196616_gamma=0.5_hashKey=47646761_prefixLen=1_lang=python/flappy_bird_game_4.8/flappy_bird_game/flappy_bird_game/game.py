"""
Game orchestration module for the Flappy Bird game.
This module implements the main Game class that manages the game state,
orchestrates step-by-step execution, handles collisions, scoring, and resets.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Main game class that orchestrates the Flappy Bird gameplay.
    
    Attributes:
        world_width (int): Width of the game world
        world_height (int): Height of the game world
        gravity (float): Gravity acceleration applied to the bird
        pipe_speed (float): Horizontal speed of pipes
        bird (Bird): The bird entity
        pipes (List[Pipe]): List of active pipes
        score (int): Current game score
        state (str): Current game state ('running', 'game_over', 'completed')
        end_when_no_pipes (bool): Whether game ends when no pipes remain
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a Game instance.
        
        Args:
            world_width (int): Width of the game world
            world_height (int): Height of the game world
            gravity (float): Gravity acceleration
            pipe_speed (float): Horizontal speed of pipes
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False
    
    def step(self) -> None:
        """
        Execute one simulation step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        # Reset collision flag
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Skip collision check if bird is already dead
            if not self.bird.alive:
                continue
            
            # Check collision with pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
            
            # Handle scoring when bird passes pipe
            if pipe.active and self.bird.x > pipe.x + pipe.width:
                pipe.active = False
                if not pipe.scored:
                    pipe.scored = True
                    self.score += 1
        
        # Check if all pipes are off-screen and game should end
        if self.end_when_no_pipes:
            if not any(pipe.active for pipe in self.pipes):
                self.state = "completed"
    
    def flap(self) -> None:
        """
        Make the bird flap.
        Applies upward impulse to the bird's vertical velocity.
        """
        if self.state == "running":
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe
            width (int): Width of the pipe
            gap_y (float): Y-coordinate of the gap center
            gap_size (int): Height of the gap
            
        Returns:
            Pipe: The newly created pipe
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict: Dictionary containing game state information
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
            "completed": self.state == "completed"
        }