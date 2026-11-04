"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float = 0.5, 
                 pipe_speed: float = 2.0, bird_start_x: float = 100.0, 
                 bird_start_y: float = 300.0):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            bird_start_x: Initial horizontal position of the bird
            bird_start_y: Initial vertical position of the bird
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=bird_start_x,
            y=bird_start_y,
            width=30,
            height=20,
            flap_impulse=8.0,
            gravity=gravity
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False
        
    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        
        This only affects the bird if the game is running.
        """
        if self.state == 'running':
            self.bird.flap()
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
        
    def step(self) -> None:
        """
        Advance the game by one time step.
        
        Applies physics, movement, collision detection, and scoring.
        Updates game state based on collisions or completion conditions.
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
                
            # Check scoring - bird passed pipe and pipe not yet scored
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Check if all pipes are off-screen and no more pipes should be added
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = 'completed'
                
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears pipes, resets bird position and state, and resets score.
        """
        self.bird.reset(x=100.0, y=300.0)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
        
    def get_state(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare pipe data for serialization
        pipe_data = []
        for pipe in self.pipes:
            pipe_data.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
            
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_vy': self.bird.vy,
            'pipes': pipe_data,
            'score': self.score,
            'state': self.state
        }