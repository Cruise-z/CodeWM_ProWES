"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 end_when_no_pipes: bool = True):
        """
        Initialize the game.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at default position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty pipes list
        self.pipes: List[Pipe] = []
        
        # Game state variables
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
        Advance the game by one step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        # If game is not running, do nothing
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
                
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
                
        # Check if all pipes are off-screen and game should end
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Pipe's x position (left edge)
            width: Pipe width
            gap_y: Center y position of the gap
            gap_size: Height of the gap between pipes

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
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """
        Get current game state as a dictionary.

        Returns:
            Dictionary containing game state information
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
        
        # Return full state
        return {
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed',
            'bird': bird_data,
            'pipes': pipes_data
        }