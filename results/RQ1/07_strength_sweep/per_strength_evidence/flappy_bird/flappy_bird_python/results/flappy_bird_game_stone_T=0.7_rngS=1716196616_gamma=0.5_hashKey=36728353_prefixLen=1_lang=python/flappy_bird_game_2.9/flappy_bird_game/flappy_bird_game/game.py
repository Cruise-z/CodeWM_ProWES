"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game logic.
    
    Handles game state, bird physics, pipe movement, collision detection,
    scoring, and game progression.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True):
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether to end game when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at center of world
        self.bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=30,
            gravity=gravity
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """Make the bird flap upward."""
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies physics, updates positions, checks collisions, and handles scoring.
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
            self._set_game_over()
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self._set_game_over()
                return
                
        # Handle scoring
        for pipe in self.pipes:
            if (pipe.active and 
                not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                self.score += 1
                pipe.scored = True
        
        # Remove off-screen pipes and check for game completion
        self._cleanup_pipes()
        
        # Check if game should be completed
        if (self.end_when_no_pipes and 
            not any(pipe.active for pipe in self.pipes)):
            self.state = 'completed'

    def _set_game_over(self) -> None:
        """Set the game state to game over and mark bird as collided."""
        self.state = 'game_over'
        self.bird.collided = True

    def _cleanup_pipes(self) -> None:
        """Remove off-screen inactive pipes and mark remaining pipes as inactive."""
        # Filter out pipes that are completely off-screen to the left
        active_pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Mark remaining pipes as inactive if they're off-screen to the right
        for pipe in active_pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False
                
        self.pipes = active_pipes

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(
            x=self.world_width // 3,
            y=self.world_height // 2
        )
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """Get current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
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
            ]
        }