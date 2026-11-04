"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinates between game entities,
and handles the overall game state and flow.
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
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game state, and coordinates
    interactions between the ball, paddle, bricks, and score system.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        self.running = True
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state if not game over
            if not self.game_over:
                self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)

    def _handle_events(self) -> None:
        """Handle Pygame events such as quitting and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            
            # Handle key presses for paddle movement
            if event.type == pygame.KEYDOWN:
                if event.key == pygame.K_LEFT:
                    self.paddle.move(-1)
                elif event.key == pygame.K_RIGHT:
                    self.paddle.move(1)
                elif event.key == pygame.K_r and self.game_over:
                    # Reset game if 'r' is pressed after game over
                    self._reset_game()

    def _update(self) -> None:
        """Update the game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle ball-wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle ball-paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, 
            self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect,
                    brick.rect
                )
                if horizontal_bounce or vertical_bounce:
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                    brick.destroy()
        
        # Check if ball is out of bounds (lose life)
        if self.ball.y > self.screen_height:
            if self.score.lose_life():
                self.game_over = True
            else:
                # Reset ball position
                self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
        
        # Update score
        if self.score.update(self.bricks):
            self.win = True
            self.game_over = True

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen, 
            (255, 255, 255), 
            self.paddle.rect
        )
        
        # Draw the ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw game over or win message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            if self.win:
                text = game_over_font.render("You Win!", True, (0, 255, 0))
            else:
                text = game_over_font.render("Game Over", True, (255, 0, 0))
            text_rect = text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(text, text_rect)
            
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press 'R' to Restart", True, (255, 255, 255))
            restart_rect = restart_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2 + 60))
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()

    def _reset_game(self) -> None:
        """Reset the game to its initial state."""
        # Reset game entities
        self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
        self.paddle = Paddle(self.screen_width // 2, self.screen_height - 50)
        self._create_bricks()
        self.score = Score()
        
        # Reset game state
        self.game_over = False
        self.win = False