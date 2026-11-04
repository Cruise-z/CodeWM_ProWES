"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = False):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(
            x=100.0,
            y=300.0,
            width=30,
            height=20,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
    
    def flap(self) -> None:
        """
        Make the bird flap if the game is running.
        """
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def step(self) -> None:
        """
        Advance the game state by one step.
        Applies physics, movement, collision detection, and scoring.
        """
        # Early exit if game is not running
        if self.state != 'running':
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check for boundary collision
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
        
        # Check for scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird passed the pipe (bird's right edge passed pipe's left edge)
                if self.bird.x + self.bird.width > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = 'completed'
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird to initial state
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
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