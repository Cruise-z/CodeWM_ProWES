"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity/movement application, collision checks,
scoring, reset, and completion handling.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Main game class that orchestrates the Flappy Bird gameplay.
    
    Attributes:
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Gravity constant applied to the bird.
        pipe_speed (float): Speed at which pipes move horizontally.
        bird (Bird): The bird character in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current game score.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether game ends when no pipes remain.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world.
            world_height (int): Height of the game world.
            gravity (float): Gravity constant applied to the bird.
            pipe_speed (float): Speed at which pipes move horizontally.
            end_when_no_pipes (bool): Whether game ends when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=world_height // 2, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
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
            pipe.move(self.pipe_speed)
        
        # Check boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self._handle_collision()
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self._handle_collision()
                return
        
        # Handle scoring
        self._check_scoring()
        
        # Check if game should end due to no pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"
    
    def _handle_collision(self) -> None:
        """
        Internal method to handle collision logic.
        Sets game state to 'game_over' and marks bird as collided.
        """
        self.state = "game_over"
        self.bird.collided = True
    
    def _check_scoring(self) -> None:
        """
        Internal method to check if bird has passed any pipes for scoring.
        """
        for pipe in self.pipes:
            if (pipe.active and not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                pipe.scored = True
                self.score += 1
    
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
            x (float): Horizontal position of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Vertical position of the pipe's gap center.
            gap_size (int): Height of the pipe's gap.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(x=100, y=self.world_height // 2)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict: Dictionary containing game state information.
        """
        return {
            "score": self.score,
            "game_over": self.state == "game_over",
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
            "world_width": self.world_width,
            "world_height": self.world_height,
            "gravity": self.gravity,
            "pipe_speed": self.pipe_speed
        }