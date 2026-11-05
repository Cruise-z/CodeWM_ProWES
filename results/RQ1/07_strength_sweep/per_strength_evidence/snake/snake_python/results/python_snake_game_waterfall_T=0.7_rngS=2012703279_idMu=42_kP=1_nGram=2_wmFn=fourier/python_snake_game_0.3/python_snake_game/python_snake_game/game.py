"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages
the interaction between game components.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game components.
    
    This class manages the game loop, user input, and coordination
    between the snake, food, and collision detection systems.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake and food segment in pixels
            initial_snake_position: Starting position of the snake (x, y)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game components
        self.snake = Snake(initial_snake_position, segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Setup pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        and food generation when needed.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        food_position = self.food.position
        
        # Check if snake ate food
        if Collision.check_collision(snake_head, food_position, self.segment_size):
            # Grow the snake and increase score
            self.snake.grow()
            self.score += 10
            
            # Generate new food
            self.food.generate_food(self.snake.segments)
            
        # Check boundary collision
        if Collision.check_boundary_collision(snake_head, 
                                             self.screen_width, 
                                             self.screen_height, 
                                             self.segment_size):
            self.game_over = True
            
        # Check self collision
        if Collision.check_self_collision(self.snake.segments, self.segment_size):
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game surface.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size))
            
        # Draw the food
        pygame.draw.rect(self.screen, (255, 0, 0), 
                       self.food.get_rect())
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling input, updates, and rendering.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        if self.game_over:
            return "game_over"
        else:
            return "quit"