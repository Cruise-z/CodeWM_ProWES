"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Orchestrates the Flappy Bird game state and logic.
    
    Attributes:
        world_width (int): The width of the game world.
        world_height (int): The height of the game world.
        gravity (float): The gravity constant applied to the bird.
        pipe_speed (float): The speed at which pipes move horizontally.
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): The current game score.
        state (str): The current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether the game ends when no pipes remain.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initializes a new Game instance.
        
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
        self.bird = Bird(x=100, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = True

    def step(self) -> None:
        """
        Advances the game state by one step.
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
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            pipe.move(self.pipe_speed)
            
            # Check collision with pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Scoring logic: when bird passes the pipe's trailing edge and it hasn't been scored yet
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
        
        # Remove inactive pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not self.pipes:
            self.state = 'completed'

    def flap(self) -> None:
        """
        Makes the bird flap, applying an upward impulse.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Adds a new pipe to the game.
        
        Args:
            x (float): The x-coordinate of the pipe.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the pipe gap.
            gap_size (int): The height of the pipe gap.
            
        Returns:
            Pipe: The newly created pipe.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Resets the game to its initial state.
        """
        self.bird.reset(x=100, y=300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """
        Gets the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: Dictionary containing the game state information.
        """
        return {
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy,
            'pipes': [
                {
                    'x': pipe.x,
                    'width': pipe.width,
                    'gap_y': pipe.gap_y,
                    'gap_size': pipe.gap_size,
                    'active': pipe.active,
                    'scored': pipe.scored
                } for pipe in self.pipes
            ],
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed'
        }