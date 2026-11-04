"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with specified parameters.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at default position
        self.bird = Bird(x=100.0, y=300.0, width=30, height=30)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = True

    def step(self) -> None:
        """
        Advance the game state by one time step.
        Applies physics, movement, collision detection, and scoring.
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
            
            # Check collision with pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Scoring logic: check if bird passed pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
                
        # Remove inactive pipes and check for completion
        self.pipes = [p for p in self.pipes if p.active]
        
        # Check if game should complete due to no pipes
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the gap center
            gap_size: Height of the gap

        Returns:
            The newly created Pipe object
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
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'width': self.bird.width,
            'height': self.bird.height,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipe_state = {
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            }
            pipes_state.append(pipe_state)
            
        # Return full state
        return {
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'state': self.state,
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed
        }