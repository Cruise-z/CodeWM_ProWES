"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0,
                 bird_x: float = 100, bird_y: float = 300,
                 bird_width: int = 30, bird_height: int = 20,
                 end_when_no_pipes: bool = False):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            bird_width: Width of the bird
            bird_height: Height of the bird
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(bird_x, bird_y, bird_width, bird_height)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes
    
    def flap(self) -> None:
        """Make the bird flap if it's alive."""
        if self.bird.alive:
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def step(self) -> None:
        """Advance the game by one time step."""
        # Reset collision flag at start of step
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = 'game_over'
            return
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            # Move pipe
            pipe.move(self.pipe_speed)
            
            # Skip collision checks for inactive pipes
            if not pipe.active:
                continue
                
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = 'game_over'
                return
            
            # Scoring: check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Check if all pipes are off-screen and game should end
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
    
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(100, 300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare pipe data
        pipes_data = []
        for pipe in self.pipes:
            pipes_data.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size
            })
        
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
                'width': self.bird.width,
                'height': self.bird.height,
                'alive': self.bird.alive,
                'collided': self.bird.collided
            },
            'pipes': pipes_data,
            'score': self.score,
            'state': self.state
        }