"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
various components of the snake game including the snake, food,
and collision detection.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 cell_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and cell size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Clock for controlling game speed
        self._clock = pygame.time.Clock()
        
        # Colors
        self._black = (0, 0, 0)
        self._white = (255, 255, 255)
        self._green = (0, 255, 0)
        self._red = (255, 0, 0)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self._restart_game()
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collision with food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
    
    def _draw(self) -> None:
        """
        Draw all game elements on the screen.
        """
        # Fill screen with black
        self._screen.fill(self._black)
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                self._green,
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            self._red,
            pygame.Rect(
                self._food.position[0],
                self._food.position[1],
                self._cell_size,
                self._cell_size
            )
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, self._white)
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, self._white)
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, self._white)
            
            # Center the game over text
            game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake(
            initial_position=(self._screen_width // 2, self._screen_height // 2)
        )
        self._food.generate_food()
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution cycle including
        event handling, game updates, and rendering.
        """
        running = True
        while running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                running = False