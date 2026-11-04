"""
Game orchestration module for the Snake Game.

This module implements the main Game class which orchestrates the game loop,
manages the snake, food, and collision detection, and controls the overall game flow.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game loop, snake movement, food generation,
    collision detection, and game state management.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600, 
                 segment_size: int = 20):
        """
        Initialize the Game with specified screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels (default: 800)
            screen_height: Height of the game screen in pixels (default: 600)
            segment_size: Size of each snake segment in pixels (default: 20)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=screen_width,
            grid_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state
        self.running = True
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if not self.game_over:
                        self._handle_keydown(event.key)
                    else:
                        # Restart game on spacebar after game over
                        if event.key == pygame.K_SPACE:
                            self._reset_game()
            
            if not self.game_over:
                # Update game state
                self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(10)  # 10 FPS for smooth gameplay
        
        pygame.quit()
        return None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update game state including snake movement, food checking, and collision detection.
        """
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        head = self.snake.get_head()
        
        # Check for collisions
        if self._check_collisions(head):
            self.game_over = True
            return
        
        # Check if snake ate the food
        if self._check_food_eaten(head):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def _check_collisions(self, head: Tuple[int, int]) -> bool:
        """
        Check for all possible collisions.
        
        Args:
            head: Current head position of the snake
            
        Returns:
            True if collision detected, False otherwise
        """
        # Check collision with boundaries
        if Collision.check_collision_with_boundary(
            head, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            return True
        
        # Check collision with self
        if Collision.check_collision_with_self(
            head, 
            self.snake.get_body()[1:]
        ):
            return True
        
        return False
    
    def _check_food_eaten(self, head: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            head: Current head position of the snake
            
        Returns:
            True if food was eaten, False otherwise
        """
        return Collision.check_eating_food(
            head, 
            self.food.get_position()
        )
    
    def _render(self) -> None:
        """
        Render the game elements on the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        if not self.game_over:
            # Draw snake
            for segment in self.snake.get_body():
                pygame.draw.rect(
                    self.screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
                )
            
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
        else:
            # Draw game over message
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 50))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.generate_food()
        self.score = 0
        self.game_over = False