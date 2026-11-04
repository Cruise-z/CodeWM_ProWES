"""
Game orchestration for the Flappy Bird implementation.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
"""

from typing import List, Dict, Any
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
        end_when_no_pipes (bool): Whether to end game when no pipes remain
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.
        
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
        self.bird = Bird(x=100.0, y=300.0, width=30, height=30)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False
    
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
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
        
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
            if pipe.active and self.bird.x > pipe.x + pipe.width:
                pipe.active = False
                if not pipe.scored:
                    pipe.scored = True
                    self.score += 1
        
        # Check if all pipes are gone and end condition is set
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"
    
    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        """
        if self.state == "running":
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe
            width (int): Width of the pipe
            gap_y (float): Vertical position of the pipe's gap center
            gap_size (int): Height of the pipe's gap
            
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
        self.bird.reset(x=100.0, y=300.0)
        self.pipes.clear()
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: Dictionary containing game state information
        """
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
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": pipes_data
        }