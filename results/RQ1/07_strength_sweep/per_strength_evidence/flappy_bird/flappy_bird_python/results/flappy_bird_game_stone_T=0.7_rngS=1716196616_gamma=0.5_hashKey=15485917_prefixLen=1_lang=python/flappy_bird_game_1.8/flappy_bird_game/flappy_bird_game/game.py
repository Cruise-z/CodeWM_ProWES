"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.

        Args:
            world_width: The width of the game world.
            world_height: The height of the game world.
            gravity: The gravity constant applied to the bird.
            pipe_speed: The speed at which pipes move horizontally.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize the bird at a fixed starting position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = True

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        """
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """
        Advance the game by one time step.
        Applies physics, movement, collision detection, and scoring.
        """
        # Skip step if game is not running
        if self.state != 'running':
            return
            
        # Apply gravity to the bird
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
            if not pipe.active:
                continue
                
            # Move the pipe
            pipe.move(-self.pipe_speed)
            
            # Check for collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Scoring: Check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
                
        # Check if all pipes are inactive and end condition is met
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: The x-coordinate of the pipe.
            width: The width of the pipe.
            gap_y: The y-coordinate of the center of the gap.
            gap_size: The height of the gap between the upper and lower parts.

        Returns:
            The newly created Pipe instance.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird to initial position
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            A dictionary containing the current game state.
        """
        # Prepare pipe data for serialization
        pipes_data = [
            {
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size
            }
            for pipe in self.pipes
        ]
        
        return {
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy
            },
            'score': self.score,
            'state': self.state,
            'pipes': pipes_data
        }