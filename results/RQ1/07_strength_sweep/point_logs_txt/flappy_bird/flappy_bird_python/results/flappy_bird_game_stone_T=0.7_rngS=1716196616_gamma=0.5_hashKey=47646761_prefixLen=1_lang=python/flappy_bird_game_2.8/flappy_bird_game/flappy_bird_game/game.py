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
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Gravity constant applied to the bird.
        pipe_speed (float): Speed at which pipes move horizontally.
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current game score.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether to end game when no pipes remain.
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
            end_when_no_pipes (bool): Whether to end game when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=world_width // 3, y=world_height // 2, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = end_when_no_pipes
    
    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its velocity.
        """
        if self.state == "running":
            self.bird.flap()
    
    def step(self) -> None:
        """
        Advance the game state by one time step.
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
            self.bird.collided = True
            self.state = "game_over"
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
            
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = "game_over"
                return
        
        # Handle scoring
        for pipe in self.pipes:
            if not pipe.active:
                continue
            
            # Check if bird has passed the pipe's trailing edge
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
        
        # Remove off-screen pipes and potentially end game
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should end due to no pipes remaining
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = "completed"
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Vertical center position of the gap.
            gap_size (int): Height of the gap.
            
        Returns:
            Pipe: The newly created pipe.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird to initial position
        self.bird.reset(x=self.world_width // 3, y=self.world_height // 2)
        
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
        
        # Return full state
        return {
            "bird": bird_state,
            "pipes": pipes_state,
            "score": self.score,
            "state": self.state
        }