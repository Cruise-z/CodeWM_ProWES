"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = False):
        """
        Initialize the game with given parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Horizontal speed of pipes
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20
        )
        
        # Initialize empty pipes list
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
    
    def step(self) -> None:
        """
        Execute one step of the game simulation.
        Applies physics, movement, collision detection, and scoring.
        """
        # Early exit if game is over
        if self.state != "running":
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            # Move pipe left
            pipe.move(-self.pipe_speed)
            
            # Skip collision checks for inactive pipes
            if not pipe.active:
                continue
                
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
            
            # Scoring: check if bird passed the pipe
            # Bird is to the right of the pipe's right edge
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
        
        # Remove inactive pipes that have moved off-screen
        self.pipes = [p for p in self.pipes if p.x + p.width > 0]
        
        # Check for game completion (no active pipes and end_when_no_pipes is True)
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = "completed"
    
    def flap(self) -> None:
        """
        Make the bird flap, changing its vertical velocity.
        """
        if self.state == "running":
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: X-coordinate of the pipe
            width: Width of the pipe
            gap_y: Y-coordinate of the top of the gap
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
        # Reset bird to initial position
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict:
        """
        Get current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": [
                {
                    "x": pipe.x,
                    "width": pipe.width,
                    "gap_y": pipe.gap_y,
                    "gap_size": pipe.gap_size,
                    "active": pipe.active,
                    "scored": pipe.scored
                } for pipe in self.pipes
            ],
            "score": self.score,
            "state": self.state
        }