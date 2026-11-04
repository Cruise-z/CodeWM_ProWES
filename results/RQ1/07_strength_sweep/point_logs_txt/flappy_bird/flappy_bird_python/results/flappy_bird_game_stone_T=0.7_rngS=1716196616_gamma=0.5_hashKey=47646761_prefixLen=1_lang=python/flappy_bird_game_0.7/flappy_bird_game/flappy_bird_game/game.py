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
    - Game state transitions
    """

    def __init__(self, world_width: int, world_height: int, gravity: float = 0.5,
                 pipe_speed: float = 3.0, bird_start_x: float = 100.0,
                 bird_start_y: float = 300.0):
        """Initialize the game with world dimensions and default settings.
        
        Args:
            world_width: Width of the game world in pixels
            world_height: Height of the game world in pixels
            gravity: Acceleration applied to the bird each frame
            pipe_speed: Speed at which pipes move horizontally
            bird_start_x: Initial horizontal position of the bird
            bird_start_y: Initial vertical position of the bird
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at starting position
        self.bird = Bird(
            x=bird_start_x,
            y=bird_start_y,
            flap_impulse=-8.0,
            gravity=gravity
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def flap(self) -> None:
        """Make the bird flap, applying upward impulse."""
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
        # Skip steps if game is over
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self._end_game()
            return
            
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(self.pipe_speed)
            
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self._end_game()
                return
                
            # Handle scoring when bird passes pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
                
        # Remove off-screen pipes and check for completion
        self._cleanup_pipes()
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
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

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position,
        clears all pipes, resets the score, and sets the game back to running.
        """
        # Reset bird
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing:
            - bird: Dictionary with bird's properties
            - pipes: List of dictionaries with pipe properties
            - score: Current score
            - state: Current game state ('running', 'game_over', 'completed')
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

    def _end_game(self) -> None:
        """Internal method to end the game due to collision."""
        self.state = 'game_over'
        self.bird.collided = True

    def _cleanup_pipes(self) -> None:
        """Remove pipes that have moved completely off-screen."""
        # Filter out inactive pipes that are off-screen
        self.pipes = [pipe for pipe in self.pipes if pipe.active and pipe.x + pipe.width >= 0]