"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game's core mechanics including:
    - Bird physics and movement
    - Pipe generation and movement
    - Collision detection
    - Scoring system
    - Game state management
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_start_x: float = 100, bird_start_y: float = 300,
                 end_when_no_pipes: bool = True):
        """Initialize the game with specified parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Horizontal speed of pipes
            bird_start_x: Initial horizontal position of the bird
            bird_start_y: Initial vertical position of the bird
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(bird_start_x, bird_start_y)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = end_when_no_pipes

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Advance the game state by one time step.
        
        This method handles:
        - Applying gravity to the bird
        - Updating bird position
        - Moving pipes
        - Checking for collisions
        - Handling scoring
        - Managing game state transitions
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
            
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
        # Handle scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
                
        # Remove off-screen pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the gap center
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears pipes,
        resets the score, and sets the game state back to running.
        """
        self.bird.reset(100, 300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing:
            - bird: Dictionary with bird's x, y, and vy
            - pipes: List of dictionaries representing active pipes
            - score: Current score
            - state: Current game state ('running', 'game_over', 'completed')
        """
        # Prepare bird data
        bird_data = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy
        }
        
        # Prepare pipes data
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