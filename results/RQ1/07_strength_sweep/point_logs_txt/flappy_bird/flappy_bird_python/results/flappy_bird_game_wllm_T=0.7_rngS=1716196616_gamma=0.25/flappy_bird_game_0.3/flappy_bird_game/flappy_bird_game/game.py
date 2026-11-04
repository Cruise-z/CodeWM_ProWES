"""
Game orchestration module for the Flappy Bird implementation.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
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
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current score of the game.
        state (str): Current state of the game ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether the game ends when no pipes remain.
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
            end_when_no_pipes (bool): Whether the game ends when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=world_height // 2, width=30, height=30)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes
    
    def step(self) -> None:
        """
        Advance the game by one time step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        if self.state != 'running':
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check collisions with pipes
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Handle scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird has passed the pipe
                if self.bird.x > pipe.x + pipe.width:
                    pipe.scored = True
                    self.score += 1
        
        # Remove inactive pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'
    
    def flap(self) -> None:
        """
        Make the bird flap, changing its vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Vertical center of the gap in the pipe.
            gap_size (int): Height of the gap in the pipe.
            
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
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """
        Get the current state of the game as a dictionary.
        
        Returns:
            Dict: Dictionary containing the game state including bird, pipes, score, and state.
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'width': self.bird.width,
            'height': self.bird.height,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipe_state = {
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            }
            pipes_state.append(pipe_state)
        
        # Return full game state
        return {
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'state': self.state
        }