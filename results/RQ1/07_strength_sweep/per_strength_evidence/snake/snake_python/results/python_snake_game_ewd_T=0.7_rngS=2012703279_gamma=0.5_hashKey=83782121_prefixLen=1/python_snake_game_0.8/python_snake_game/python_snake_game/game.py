"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game loop and manages game state.
    
    This class handles the initialization of game components, the main game loop,
    input handling, and the overall game flow.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen and grid dimensions.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid cell in pixels
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=grid_width, grid_height=grid_height,
                         segment_size=segment_size)
        self.collision = Collision(grid_width=grid_width, grid_height=grid_height,
                                   segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction,
        preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        food consumption, and game over conditions.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake):
            self.game_over = True
            
        # Check for self collision
        if self.snake.check_collision_with_self():
            self.game_over = True
    
    def draw_game(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, score, and game over message.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1],
                                 self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        
        Clears the snake, generates new food, resets score, and clears game over state.
        """
        self.snake = Snake(segment_size=self.segment_size)
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating game state, and rendering graphics.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update_game_state()
            self.draw_game()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        pygame.quit()