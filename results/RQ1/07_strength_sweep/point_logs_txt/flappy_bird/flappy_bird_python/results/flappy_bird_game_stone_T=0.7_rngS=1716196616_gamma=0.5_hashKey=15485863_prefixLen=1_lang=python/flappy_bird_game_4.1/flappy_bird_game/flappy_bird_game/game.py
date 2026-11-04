"""Game orchestration module for the Flappy Bird game."""

from typing import List, Dict, Tuple
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Horizontal speed of pipes
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize the bird at the center of the world
        self.bird = Bird(
            x=100,
            y=world_height // 2,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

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
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap between pipes

        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def step(self) -> None:
        """Advance the game by one time step."""
        # Reset game state for this step
        collision_detected = False
        
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = "game_over"
            collision_detected = True
        
        # Move pipes and check for collisions
        if not collision_detected:
            # Move all pipes
            for pipe in self.pipes:
                pipe.move(-self.pipe_speed)
                
                # Check if pipe is off-screen and inactive
                if pipe.x + pipe.width < 0:
                    pipe.active = False
                
                # Skip collision checks for inactive pipes
                if not pipe.active:
                    continue
                
                # Check for pipe collision
                if bird_hits_pipe(self.bird, pipe, self.world_height):
                    self.bird.collided = True
                    self.state = "game_over"
                    collision_detected = True
                    pipe.active = False
                    break
                
                # Scoring: check if bird passed the pipe
                if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
        
        # Check for game completion (no active pipes and end condition)
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(x=100, y=self.world_height // 2)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information
        """
        # Prepare bird state
        bird_state = {
            "x": self.bird.x,
            "y": self.bird.y,
            "vy": self.bird.vy,
            "alive": self.bird.alive,
            "collided": self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipes_state.append({
                "x": pipe.x,
                "width": pipe.width,
                "gap_y": pipe.gap_y,
                "gap_size": pipe.gap_size,
                "active": pipe.active,
                "scored": pipe.scored
            })
        
        return {
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed",
            "bird": bird_state,
            "pipes": pipes_state
        }