"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
"""

from typing import List, Dict
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Orchestrates the Flappy Bird game mechanics.
    
    Attributes:
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Gravity acceleration applied to the bird.
        pipe_speed (float): Speed at which pipes move leftward.
        bird (Bird): The bird character in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current score of the game.
        state (str): Current state of the game ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether the game ends when no pipes remain.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world.
            world_height (int): Height of the game world.
            gravity (float): Gravity acceleration applied to the bird.
            pipe_speed (float): Speed at which pipes move leftward.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird()
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = True
    
    def step(self) -> None:
        """
        Advance the game by one time step.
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
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            # Move pipe leftward
            pipe.move(-self.pipe_speed)
            
            # Check pipe collision if bird is still alive
            if self.bird.alive and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
            
            # Handle scoring for passed pipes
            # Check if bird has passed the trailing edge of the pipe and it hasn't been scored
            if (not pipe.scored and 
                self.bird.x > pipe.x + pipe.width):
                pipe.scored = True
                self.score += 1
        
        # Remove inactive pipes (those that have moved off-screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not self.pipes:
            self.state = "completed"
    
    def flap(self) -> None:
        """
        Make the bird flap if the game is running.
        """
        if self.state == "running":
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe's left edge.
            width (int): Width of the pipe.
            gap_y (float): Vertical position of the pipe's gap center.
            gap_size (int): Height of the pipe's gap.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.bird.reset()
        self.pipes.clear()
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = True
    
    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dict: Dictionary containing game state information.
        """
        return {
            "world_width": self.world_width,
            "world_height": self.world_height,
            "gravity": self.gravity,
            "pipe_speed": self.pipe_speed,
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
            "state": self.state,
            "end_when_no_pipes": self.end_when_no_pipes
        }