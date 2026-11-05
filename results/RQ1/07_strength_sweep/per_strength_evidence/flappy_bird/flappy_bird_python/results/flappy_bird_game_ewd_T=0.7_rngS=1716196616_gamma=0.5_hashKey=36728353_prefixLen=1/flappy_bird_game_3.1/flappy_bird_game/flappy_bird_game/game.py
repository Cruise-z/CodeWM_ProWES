"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Optional
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game logic with deterministic step-by-step execution."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 end_when_no_pipes: bool = True):
        """
        Initialize the Game instance.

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
        
        # Initialize bird at default position
        self.bird = Bird(
            x=80.0,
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

    def step(self) -> None:
        """
        Execute one step of the game logic.
        
        Applies gravity to the bird, moves pipes, checks collisions,
        updates scores, and handles game state transitions.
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
                
        # Handle scoring for passed pipes
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird has passed the pipe (bird's x is greater than pipe's x + width)
                if self.bird.x > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
                    
        # Remove inactive pipes and check for game completion
        self._cleanup_pipes()
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        
        Applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap

        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears all pipes, resets bird position and state, and resets score.
        """
        # Reset bird
        self.bird.reset(x=80.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information:
            - score: Current score
            - state: Current game state ('running', 'game_over', 'completed')
        """
        return {
            'score': self.score,
            'state': self.state
        }

    def _cleanup_pipes(self) -> None:
        """
        Internal method to clean up inactive pipes and mark them as inactive.
        
        Removes pipes that are off-screen and marks remaining pipes as inactive
        if they are no longer relevant.
        """
        # Remove pipes that are completely off-screen to the left
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Mark pipes as inactive if they are off-screen to the left
        for pipe in self.pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False