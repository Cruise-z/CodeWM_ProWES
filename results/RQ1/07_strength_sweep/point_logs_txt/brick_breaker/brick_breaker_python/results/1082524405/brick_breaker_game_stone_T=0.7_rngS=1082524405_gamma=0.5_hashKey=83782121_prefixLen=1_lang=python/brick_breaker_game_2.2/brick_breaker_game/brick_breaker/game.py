"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the main game loop, initializing game components
and managing the flow of gameplay.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the initialization of game components, the main game loop,
    and the coordination of game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        This method creates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution cycle, including input handling,
        updating game state, and rendering graphics.
        """
        self.running = True
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up
        pygame.quit()
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check for collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process one collision per frame for simplicity
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen and draws all game objects.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()