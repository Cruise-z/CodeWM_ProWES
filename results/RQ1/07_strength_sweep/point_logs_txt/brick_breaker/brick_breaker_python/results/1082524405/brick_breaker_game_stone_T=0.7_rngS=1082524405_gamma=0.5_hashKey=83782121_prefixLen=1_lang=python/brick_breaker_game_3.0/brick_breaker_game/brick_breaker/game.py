"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing game components
and coordinating their interactions during gameplay.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, coordinates the movement of game objects,
    handles collisions, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (int): Width of the game window (default: 800).
            screen_height (int): Height of the game window (default: 600).
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Assign different point values to bricks
                points = 10 + (row * 5)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution flow including event processing,
        updating game state, and rendering graphics.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Clamp paddle to screen bounds
            self.paddle.clamp_to_bounds(0, self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Check for collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check game end conditions
            if self.score.is_game_won(self.bricks):
                print("Congratulations! You won!")
                self.running = False
                
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit pygame
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            # Reverse vertical velocity when hitting paddle
            self.ball.bounce(vertical=True)
            
            # Adjust horizontal velocity based on where ball hits paddle
            paddle_center = self.paddle.x + self.paddle.width / 2
            hit_pos = (self.ball.x - paddle_center) / (self.paddle.width / 2)
            self.ball.set_velocity(hit_pos * self.ball.speed, -abs(self.ball.get_velocity()[1]))
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                
        # Wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom collision (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            print("Game Over!")
            self.running = False

    def _draw(self) -> None:
        """Draw all game objects to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            pygame.Rect(
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def update(self) -> None:
        """
        Update game state.
        
        This method is called each frame to update the positions of game objects
        and handle game logic.
        """
        pass
        
    def draw(self) -> None:
        """
        Draw the current game state.
        
        This method renders all visual elements to the screen.
        """
        pass