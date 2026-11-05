"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Optional
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float, 
                 end_when_no_pipes: bool = True):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Horizontal speed of pipes
            end_when_no_pipes: Whether game ends when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(x=100.0, y=300.0, width=30, height=20)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and score
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """
        Make the bird flap if the game is running.
        """
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """
        Advance the game by one time step.
        Applies physics, movement, collision detection, and scoring.
        """
        # Only process steps if game is running
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Move pipes and check for collisions
        for pipe in self.pipes:
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Skip collision checks for inactive pipes
            if not pipe.active:
                continue
                
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Check scoring - if bird has passed the pipe and it hasn't been scored yet
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
                
        # Remove pipes that have moved off-screen
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should end due to no pipes remaining
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipe sections

        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird to initial state
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state and score
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing score and state
        """
        return {
            'score': self.score,
            'state': self.state
        }