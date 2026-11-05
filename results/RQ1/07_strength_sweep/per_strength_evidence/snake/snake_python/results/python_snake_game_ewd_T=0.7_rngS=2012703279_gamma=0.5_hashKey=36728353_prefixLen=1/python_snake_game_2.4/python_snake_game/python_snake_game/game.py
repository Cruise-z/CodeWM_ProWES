"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 cell_size: int = 20) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            initial_snake_position: Starting position for the snake
            cell_size: Size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._score = 0
        self._game_over = False
        
    def _handle_input(self) -> None:
        """
        Process user input for snake direction changes.
        
        Handles keyboard input to change snake direction while preventing
        180-degree turns.
        """
        keys = pygame.key.get_pressed()
        current_direction = self._snake.get_direction()
        
        if keys[pygame.K_UP] and current_direction != (0, 10):
            self._snake.change_direction((0, -10))
        elif keys[pygame.K_DOWN] and current_direction != (0, -10):
            self._snake.change_direction((0, 10))
        elif keys[pygame.K_LEFT] and current_direction != (10, 0):
            self._snake.change_direction((-10, 0))
        elif keys[pygame.K_RIGHT] and current_direction != (-10, 0):
            self._snake.change_direction((10, 0))
            
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        
        This method handles snake movement, food consumption, and collision
        detection. It also updates the score when food is eaten.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_size
        )
        
        # Handle food collision
        if collision_result["food_collision"]:
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
        # Handle wall or self collision
        if collision_result["wall_collision"] or collision_result["head_collision"]:
            self._game_over = True
            
    def _draw_game_elements(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
            
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size,
            food_pos[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._grid_size[0]*self._cell_size//2, 
                                                       self._grid_size[1]*self._cell_size//2))
            screen.blit(game_over_text, text_rect)
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating game result ("game_over" or "quit")
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode(
            (self._grid_size[0] * self._cell_size, 
             self._grid_size[1] * self._cell_size)
        )
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        return "game_over" if self._game_over else "quit"
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._grid_size)
        self._score = 0
        self._game_over = False