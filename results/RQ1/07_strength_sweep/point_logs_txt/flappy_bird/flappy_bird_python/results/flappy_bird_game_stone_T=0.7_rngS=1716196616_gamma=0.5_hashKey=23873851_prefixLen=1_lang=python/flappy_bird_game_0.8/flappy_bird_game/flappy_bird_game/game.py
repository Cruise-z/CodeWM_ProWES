"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and mechanics."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_start_x: float = 100.0, bird_start_y: float = 300.0):
        """
        Initialize the game with world dimensions, physics parameters, and starting bird position.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            bird_start_x: Initial x-coordinate of the bird
            bird_start_y: Initial y-coordinate of the bird
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=bird_start_x,
            y=bird_start_y,
            width=30,
            height=20,
            gravity=gravity
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False
    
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
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between the upper and lower pipe sections
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def step(self) -> None:
        """
        Advance the game state by one time step.
        
        Applies physics, updates positions, checks collisions, and handles scoring.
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
            
            # Scoring logic: check if bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Check if all pipes are off-screen and no more pipes should be added
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = 'completed'
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information including score, 
            game over status, completion status, bird position/velocity, 
            and pipe positions.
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
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed',
            'bird': bird_data,
            'pipes': pipes_data
        }