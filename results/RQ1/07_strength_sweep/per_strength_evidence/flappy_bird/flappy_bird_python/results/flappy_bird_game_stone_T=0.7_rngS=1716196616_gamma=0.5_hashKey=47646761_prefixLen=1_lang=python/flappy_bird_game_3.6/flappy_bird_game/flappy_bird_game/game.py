"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Orchestrates the Flappy Bird game mechanics.
    
    Attributes:
        world_width (int): Width of the game world
        world_height (int): Height of the game world
        gravity (float): Gravity constant applied to the bird
        pipe_speed (float): Horizontal speed of pipes
        bird (Bird): The bird entity in the game
        pipes (List[Pipe]): List of active pipes
        score (int): Current game score
        state (str): Current game state ('running', 'game_over', 'completed')
        end_when_no_pipes (bool): Whether game ends when no pipes remain
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world
            world_height (int): Height of the game world
            gravity (float): Gravity constant applied to the bird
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
        
        # Check boundary collisions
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
            
            # Check pipe collisions
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
            
            # Scoring: check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Check if all pipes are inactive and game should end
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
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
            x (float): Horizontal position of the pipe
            width (int): Width of the pipe
            gap_y (float): Vertical position of the gap center
            gap_size (int): Height of the gap
            
        Returns:
            Pipe: The newly created pipe
        """
        new_pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(new_pipe)
        return new_pipe
    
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
        # Prepare bird state
        bird_state = {
            "x": self.bird.x,
            "y": self.bird.y,
            "vy": self.bird.vy,
            "alive": self.bird.alive,
            "collided": self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipes_state.append({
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
            "game_completed": self.state == "completed",
            "bird": bird_state,
            "pipes": pipes_state,
            "world_width": self.world_width,
            "world_height": self.world_height
        }