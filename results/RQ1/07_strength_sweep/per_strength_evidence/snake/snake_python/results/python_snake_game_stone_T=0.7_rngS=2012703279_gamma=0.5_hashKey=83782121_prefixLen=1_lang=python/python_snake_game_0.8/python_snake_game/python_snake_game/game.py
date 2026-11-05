"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, updates game objects, and handles
    the main game loop execution.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = 20  # Size of each grid segment in pixels
        
        # Initialize game objects
        initial_snake_pos = (self.grid_width // 2 * self.segment_size,
                           self.grid_height // 2 * self.segment_size)
        self.snake = Snake(initial_snake_pos, self.segment_size)
        self.food = Food(self.grid_width, self.grid_height, self.segment_size)
        self.collision = Collision(self.grid_width, self.grid_height, self.segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
    
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        This method processes keyboard events to control the snake's movement.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs for direction changes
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
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_segments = self.snake.get_segments()
        snake_head = self.snake.head
        
        # Check self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            return
            
        # Check boundary collision
        if self.collision.check_boundary_collision(snake_head):
            self.game_over = True
            return
            
        # Check food collision
        food_position = self.food.get_position()
        if self.collision.check_food_collision(snake_head, food_position):
            # Snake eats food - grow and generate new food
            self.snake.grow()
            self.score += 10
            self.food.generate_food(snake_segments)
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method renders the snake, food, score, and game over message.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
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
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the game over text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        
        This method resets the snake, food, score, and game over state.
        """
        initial_snake_pos = (self.grid_width // 2 * self.segment_size,
                           self.grid_height // 2 * self.segment_size)
        self.snake.reset(initial_snake_pos)
        self.food.generate_food(self.snake.get_segments())
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input, updating
        game state, rendering graphics, and managing the game lifecycle.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS for snake movement
            
        pygame.quit()