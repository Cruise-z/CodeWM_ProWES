"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=100,
            y=300,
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
        """Make the bird flap if the game is running."""
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the top of the gap
            gap_size: Height of the gap between pipes
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def step(self) -> None:
        """Advance the game state by one step."""
        # Early exit if game is over or completed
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
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Skip collision checks for inactive pipes
            if not pipe.active:
                continue
            
            # Check collision with pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Scoring: check if bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.active or pipe.x + pipe.width > 0]
        
        # Check if game should complete
        if self.end_when_no_pipes and not self.pipes:
            self.state = 'completed'
    
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            'score': self.score,
            'state': self.state,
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
                }
                for pipe in self.pipes
            ]
        }