"""
Game orchestration module for the Flappy Bird implementation.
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
        world_width (int): Width of the game world
        world_height (int): Height of the game world
        gravity (float): Gravity acceleration applied to the bird
        pipe_speed (float): Speed at which pipes move leftward
        bird (Bird): The bird entity in the game
        pipes (List[Pipe]): List of active pipes in the game
        score (int): Current game score
        state (str): Current game state ('running', 'game_over', 'completed')
        end_when_no_pipes (bool): Whether game ends when no pipes remain
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, bird_x: float = 80, bird_y: float = 300):
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world
            world_height (int): Height of the game world
            gravity (float): Gravity acceleration applied to the bird
            pipe_speed (float): Speed at which pipes move leftward
            bird_x (float): Initial horizontal position of the bird
            bird_y (float): Initial vertical position of the bird
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=bird_x, y=bird_y, width=34, height=24)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = False
    
    def step(self) -> None:
        """
        Advance the game state by one time step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        if self.state != 'running':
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
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check scoring: bird passed pipe and pipe not yet scored
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'
    
    def flap(self) -> None:
        """
        Make the bird flap its wings, applying an upward impulse.
        """
        if self.state == 'running':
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
            Pipe: The newly created pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.bird.reset(x=80, y=300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict containing game state information:
            - bird: dict with x, y, vy, alive, collided
            - pipes: list of dicts with pipe properties
            - score: int
            - state: str
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipes_state.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
        
        return {
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'state': self.state
        }