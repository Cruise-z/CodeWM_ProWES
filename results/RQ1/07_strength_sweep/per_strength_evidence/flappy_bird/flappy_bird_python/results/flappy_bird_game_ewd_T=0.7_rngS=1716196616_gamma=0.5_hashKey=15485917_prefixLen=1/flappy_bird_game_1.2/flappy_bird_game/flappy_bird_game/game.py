"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game's state, bird, pipes, scoring, and
    game-over conditions. It provides a deterministic step-based API
    for controlling the game flow.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = False):
        """Initialize the game with world dimensions and physics parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at center of screen
        self.bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and score tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe's left edge
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def step(self) -> None:
        """Advance the game by one time step.
        
        This method applies physics, updates positions, checks collisions,
        handles scoring, and manages game state transitions.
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
            self._set_game_over()
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self._set_game_over()
                return
                
        # Handle scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird has passed the pipe's right edge
                if self.bird.x > pipe.x + pipe.width:
                    pipe.scored = True
                    self.score += 1
                    
        # Remove off-screen pipes and check for completion
        self._cleanup_pipes()
        
        # Check if game should complete due to no remaining pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def _set_game_over(self) -> None:
        """Set the game state to game over and mark bird as collided."""
        self.state = 'game_over'
        self.bird.collided = True

    def _cleanup_pipes(self) -> None:
        """Remove pipes that have moved off-screen and mark others as inactive."""
        # Mark pipes that have moved off-screen as inactive
        for pipe in self.pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False
                
        # Remove inactive pipes from the list
        self.pipes = [pipe for pipe in self.pipes if pipe.active]

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears pipes,
        resets the score, and sets the game state back to running.
        """
        # Reset bird to initial state
        self.bird.reset(
            x=self.world_width // 3,
            y=self.world_height // 2
        )
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state and score
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing:
            - 'bird': Dictionary with bird's x, y, and vy
            - 'pipes': List of dictionaries describing active pipes
            - 'score': Current score
            - 'state': Current game state ('running', 'game_over', 'completed')
        """
        # Get bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy
        }
        
        # Get pipe states
        pipes_state = []
        for pipe in self.pipes:
            if pipe.active:
                pipes_state.append({
                    'x': pipe.x,
                    'width': pipe.width,
                    'gap_y': pipe.gap_y,
                    'gap_size': pipe.gap_size
                })
                
        return {
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'state': self.state
        }