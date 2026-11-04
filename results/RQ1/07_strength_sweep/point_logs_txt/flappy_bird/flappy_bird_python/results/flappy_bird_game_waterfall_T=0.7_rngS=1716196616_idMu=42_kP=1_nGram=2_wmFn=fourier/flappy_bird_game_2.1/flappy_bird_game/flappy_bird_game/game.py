"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and mechanics."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_x: float = 100, bird_y: float = 300, 
                 bird_width: int = 30, bird_height: int = 20,
                 end_when_no_pipes: bool = True):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Horizontal speed of pipes
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            bird_width: Width of the bird
            bird_height: Height of the bird
            end_when_no_pipes: Whether game ends when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(bird_x, bird_y, bird_width, bird_height)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = end_when_no_pipes

    def flap(self) -> None:
        """Make the bird flap if the game is running."""
        if self.state == 'running':
            self.bird.flap()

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
            
        # Move pipes and check collisions
        for pipe in self.pipes:
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check if pipe is off-screen and deactivate it
            if pipe.x + pipe.width < 0:
                pipe.active = False
                continue
                
            # Check collision with pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Check scoring - only count once per pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
                
        # Remove inactive pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        
        # Check if game should complete (no active pipes and option enabled)
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the center of the gap
            gap_size: Height of the gap between pipes

        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(100, 300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information
        """
        # Serialize bird data
        bird_data = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Serialize pipes data
        pipes_data = []
        for pipe in self.pipes:
            pipes_data.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
            
        return {
            'bird': bird_data,
            'pipes': pipes_data,
            'score': self.score,
            'state': self.state
        }