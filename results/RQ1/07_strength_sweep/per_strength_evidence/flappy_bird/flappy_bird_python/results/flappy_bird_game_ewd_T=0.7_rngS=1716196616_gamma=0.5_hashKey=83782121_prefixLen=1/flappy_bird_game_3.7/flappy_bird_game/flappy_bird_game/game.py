"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity application, movement, collision detection,
scoring, reset, and game state management.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Main game class that orchestrates the Flappy Bird game mechanics.
    
    Attributes:
        world_width (int): The width of the game world.
        world_height (int): The height of the game world.
        gravity (float): The gravity constant applied to the bird.
        pipe_speed (float): The speed at which pipes move horizontally.
        bird (Bird): The bird object in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current score of the game.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether game ends when no active pipes remain.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): The width of the game world.
            world_height (int): The height of the game world.
            gravity (float): The gravity constant applied to the bird.
            pipe_speed (float): The speed at which pipes move horizontally.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=50, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False

    def step(self) -> None:
        """
        Execute one game step.
        Applies gravity to the bird, updates bird position,
        moves pipes, checks collisions, handles scoring, and manages game state.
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
                
        # Handle scoring
        for pipe in self.pipes:
            if not pipe.active:
                continue
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = "completed"

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its vertical velocity.
        """
        if self.state == "running":
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): The x-coordinate of the pipe.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the gap.
            gap_size (int): The height of the gap.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        Clears pipes, resets bird position, and resets game state.
        """
        self.pipes.clear()
        self.bird.reset(x=50, y=300)
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict: A dictionary containing the current game state information.
        """
        return {
            "score": self.score,
            "state": self.state,
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy
            },
            "pipes": [
                {
                    "x": pipe.x,
                    "width": pipe.width,
                    "gap_y": pipe.gap_y,
                    "gap_size": pipe.gap_size,
                    "active": pipe.active,
                    "scored": pipe.scored
                }
                for pipe in self.pipes
            ]
        }