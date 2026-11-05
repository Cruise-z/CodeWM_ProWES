"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Tuple
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game loop, bird physics, pipe movement,
    collision detection, scoring, and game state transitions.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """Initialize a new Game instance.
        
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
            x=100,
            y=world_height // 2,
            width=30,
            height=20
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = True
    
    def flap(self) -> None:
        """Make the bird flap if it's alive and not collided."""
        if self.state == 'running':
            self.bird.flap()
    
    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies physics, moves pipes, checks collisions, and updates game state.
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
                
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check pipe collision
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check scoring - bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
        
        # Remove off-screen pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete (no active pipes and end_when_no_pipes is True)
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the gap (top of gap)
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(100, self.world_height // 2)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
                'width': self.bird.width,
                'height': self.bird.height,
                'alive': self.bird.alive,
                'collided': self.bird.collided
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
            ],
            'score': self.score,
            'state': self.state,
            'end_when_no_pipes': self.end_when_no_pipes
        }