"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and mechanics."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with world dimensions and physics parameters.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Horizontal speed of pipes
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at starting position
        self.bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """
        Advance the game by one time step.
        
        Applies physics, updates positions, checks collisions, and handles scoring.
        """
        # Reset collision flag at start of step
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move pipes and check for collisions
        for pipe in self.pipes:
            # Move pipe
            pipe.move(self.pipe_speed)
            
            # Skip collision checking for inactive pipes
            if not pipe.active:
                continue
                
            # Check for pipe collisions
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Handle scoring when bird passes a pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Check if all pipes are off-screen and game should end
        if self.end_when_no_pipes:
            # If no active pipes remaining, game is completed
            if not any(pipe.active for pipe in self.pipes):
                self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        
        Applies an upward impulse to the bird's vertical velocity.
        """
        self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: X position of the pipe
            width: Width of the pipe
            gap_y: Y coordinate of the center of the gap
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
        
        Restores bird position, clears pipes, resets score and state.
        """
        # Reset bird to initial position
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
        self.bird.collided = False

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information:
            - bird: Dictionary with bird properties
            - pipes: List of pipe dictionaries
            - score: Current score
            - game_over: Boolean indicating if game is over
            - completed: Boolean indicating if game is completed
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vx': self.bird.vx,
            'vy': self.bird.vy,
            'width': self.bird.width,
            'height': self.bird.height,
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
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed'
        }