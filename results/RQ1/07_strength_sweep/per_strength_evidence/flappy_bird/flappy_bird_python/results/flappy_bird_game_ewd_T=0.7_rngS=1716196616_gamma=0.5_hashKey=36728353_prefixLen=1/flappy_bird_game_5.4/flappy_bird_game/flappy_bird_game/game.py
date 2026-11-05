"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game logic with deterministic step-by-step execution."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with specified parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=20
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False
        
    def flap(self) -> None:
        """
        Make the bird flap.
        This applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()
            
    def step(self) -> None:
        """
        Advance the game by one time step.
        This handles gravity, bird movement, pipe movement, collision detection,
        scoring, and state transitions.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
            
        # Check for boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
        # Handle scoring when bird passes pipes
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird has passed the pipe (bird's x is to the right of pipe's x + width)
                if self.bird.x > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
                    
        # Remove off-screen pipes and check for game completion
        self.pipes = [p for p in self.pipes if p.x + p.width > 0]
        
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        This clears pipes, resets score, and restores bird to initial position.
        """
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
        self.bird.reset(x=self.world_width // 3, y=self.world_height // 2)
        
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information:
            - score: Current score
            - game_state: Current game state ('running', 'game_over', 'completed')
            - bird: Dictionary with bird properties (x, y, vy)
            - pipes: List of dictionaries representing active pipes
        """
        return {
            'score': self.score,
            'game_state': self.state,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy
            },
            'pipes': [
                {
                    'x': pipe.x,
                    'width': pipe.width,
                    'gap_y': pipe.gap_y,
                    'gap_size': pipe.gap_size,
                    'active': pipe.active,
                    'scored': pipe.scored
                }
                for pipe in self.pipes
            ]
        }